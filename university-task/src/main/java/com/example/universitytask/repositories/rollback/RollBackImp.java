package com.example.universitytask.repositories.rollback;

import liquibase.Liquibase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;

@Repository
@RequiredArgsConstructor
public class RollBackImp implements RollBack {

    private final DataSource dataSource;


    @Override
    public void rollback(int status) {

//        final Liquibase liquibase=new Liquibase();


    }

}
