package com.example.universitytask.repositories.rollback;

import liquibase.exception.DatabaseException;
import liquibase.exception.LiquibaseException;

import java.sql.SQLException;

public interface RollbackRepo {

    void rollback(int status) throws SQLException, DatabaseException, LiquibaseException;
}
