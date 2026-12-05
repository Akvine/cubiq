package ru.akvine.cubiq.cli;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class Payload {
    private String userInput;
    private List<String> commandArguments = List.of();

    public Payload(String userInput) {
        this.userInput = userInput;
    }
}
