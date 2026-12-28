package com.example.designpatterns.chainofresponsipility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ForthHandler implements Handler {

    private final Handler nextHandler;

    public ForthHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handler(String message) throws ChainOfResponsibilityException {

        if (!"forth".equals(message)) {
            if (nextHandler == null) {
                throw new ChainOfResponsibilityException("the next handler is null");
            }
            nextHandler.handler(message);
            return;
        }
        log.info("forth handler");
    }

}
