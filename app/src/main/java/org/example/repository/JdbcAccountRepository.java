package org.example.repository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

import org.example.Database;
import org.example.model.Account;

public class JdbcAccountRepository implements AccountRepository {
    @Override
    public Optional<Account> findById(UUID id) {
        try (Connection conn = Database.connect();
        PreparedStatement stmt = conn.prepareStatement("SELECT id, owner_name, balance, currency, created_at FROM accounts where id = ?");
        ){
            stmt.setObject(1, id);
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    String name = rs.getString("owner_name");
                    BigDecimal balance = rs.getBigDecimal("balance");
                    String currency = rs.getString("currency");
                    Instant createdAt = rs.getObject("created_at", OffsetDateTime.class).toInstant();

                    Account account = new Account(id, name, balance, currency, createdAt);
                    return Optional.of(account);
                }
                else{
                    return Optional.empty();
                }
            }
        } catch(SQLException e){
            throw new RuntimeException("Could not find account " + id, e);
        }
    
    }
    @Override
    public Account save(String ownerName) {
        throw new UnsupportedOperationException();
    }
}  
