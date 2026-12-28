package com.example.designpatterns.chainofresponsipility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SecondHandler implements Handler {

    private final Handler nextHandler;

    public SecondHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handler(final String message) throws ChainOfResponsibilityException {

        if (!"second".equals(message)) {
            if (nextHandler == null) {
                throw new ChainOfResponsibilityException("the next handler is null");
            }
            nextHandler.handler(message);
            return;
        }
        log.info("second handler");
    }

}
