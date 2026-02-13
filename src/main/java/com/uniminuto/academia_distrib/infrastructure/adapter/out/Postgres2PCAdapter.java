package com.uniminuto.academia_distrib.infrastructure.adapter.out;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.stereotype.Component;

import com.uniminuto.academia_distrib.application.port.ProfesorRepositoryOutPort;
import com.uniminuto.academia_distrib.domain.model.Profesor;


import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class Postgres2PCAdapter  implements ProfesorRepositoryOutPort{
    private final DataSource dsMaster;
    private final DataSource dsSlave1;
    private final DataSource dsSlave2;
    
    @Override
    public void guardarDistribuido(Profesor profesor) {
        String txId = "tx_" + System.currentTimeMillis();
        Connection c1 = null, c2 = null, c3 = null;
        try {
            c1 = dsMaster.getConnection();
            c2 = dsSlave1.getConnection();
            c3 = dsSlave2.getConnection();

            c1.setAutoCommit(false); c2.setAutoCommit(false); c3.setAutoCommit(false);

            // FASE 0: INSERTS
            insertar(c1, profesor); 
            insertar(c2, profesor); 
            insertar(c3, profesor);

            // FASE 1: PREPARE (Estandarizamos a _m, _s1, _s2)
            c1.createStatement().execute("PREPARE TRANSACTION '" + txId + "_m'");
            c2.createStatement().execute("PREPARE TRANSACTION '" + txId + "_s1'");
            c3.createStatement().execute("PREPARE TRANSACTION '" + txId + "_s2'");

            // FASE 2: COMMIT
            c1.setAutoCommit(true); 
            c2.setAutoCommit(true); 
            c3.setAutoCommit(true);

            c1.createStatement().execute("COMMIT PREPARED '" + txId + "_m'");
            c2.createStatement().execute("COMMIT PREPARED '" + txId + "_s1'");
            c3.createStatement().execute("COMMIT PREPARED '" + txId + "_s2'");

            System.out.println("¡Éxito total! Datos confirmados en todos los nodos.");

        } catch (Exception e) {
            e.printStackTrace(); 
            System.err.println("Error original: " + e.getMessage());
            
            // ROLLBACK con los mismos IDs de la Fase 1
            rollback(c1, txId + "_m"); 
            rollback(c2, txId + "_s1"); 
            rollback(c3, txId + "_s2");
            throw new RuntimeException("Error en 2PC: " + e.getMessage());
        } finally {
            cerrar(c1); cerrar(c2); cerrar(c3);
        }
    }
    

    private void insertar(Connection c, Profesor p) throws SQLException {
        String sql = "INSERT INTO profesores (nombre, especialidad, es_tutor) VALUES (?, ?, ?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getEspecialidad());
            ps.setBoolean(3, p.isEsTutor());
            ps.executeUpdate();
        }
    }

    private void rollback(Connection c, String id) {
    try { 
        if (c != null && !c.isClosed()) {
            // 1. Salimos del modo transaccional local para poder ejecutar comandos globales
            c.setAutoCommit(true); 
            
            // 2. Intentamos limpiar la transacción preparada en Postgres
            try (var stmt = c.createStatement()) {
                stmt.execute("ROLLBACK PREPARED '" + id + "'");
            }
        }
    } catch (Exception e) {
        // Logueamos pero no lanzamos error aquí para permitir que otros nodos intenten su rollback
        System.err.println("No se pudo limpiar la transacción " + id + ": " + e.getMessage());
    }
}

    private void cerrar(Connection c) {
        try { if(c != null) c.close(); } catch(Exception e){}
    }

}

