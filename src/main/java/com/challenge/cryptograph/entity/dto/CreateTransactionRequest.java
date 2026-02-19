package com.challenge.cryptograph.entity.dto;

public record CreateTransactionRequest(String userDocument,
                                        String creditCardToken,
                                        Long value
) {

}
