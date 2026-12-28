package com.example.designpatterns.chainofresponsipility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ThirdHandler implements Handler {

    private final Handler nextHandler;

    public ThirdHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handler(final String message) throws ChainOfResponsibilityException {

        if (!"third".equals(message)) {
            if (nextHandler == null) {
                throw new ChainOfResponsibilityException("the next handler is null");
            }
            nextHandler.handler(message);
            return;
        }
        log.info("third handler");
    }

}
