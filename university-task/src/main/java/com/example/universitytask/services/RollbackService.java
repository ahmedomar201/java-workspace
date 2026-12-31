package com.example.universitytask.services;

import com.example.universitytask.repositories.rollback.RollbackRepo;
import liquibase.exception.LiquibaseException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

/**
 * Delegates database changeset rollback to the rollback DAO.
 *
 * @author abdelaziz
// * @see com..jpa.repositories.rollback.RollbackRepo
 */
@Service
@RequiredArgsConstructor
public class RollbackService {

    private final RollbackRepo rollbackDao;

    /**
     * Reverts Liquibase changesets.
     *
     * @param steps number of changesets to revert
     * @throws SQLException       if database access fails
     * @throws LiquibaseException if rollback fails
     */
    public void rollback(final int steps) throws SQLException, LiquibaseException {
        rollbackDao.rollback(steps);
    }
}
