package com.example.designpatterns.chainofresponsipility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FirstHandler implements Handler {

    private final Handler nextHandler;

    public FirstHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handler(final String message) throws ChainOfResponsibilityException {

        if (!"first".equals(message)) {
            if (nextHandler == null) {
                throw new ChainOfResponsibilityException("the next handler is null");
            }
            nextHandler.handler(message);
            return;
        }
        log.info("first handler");

    }

}

