package ru.akvine.cubiq.cli.views;

import ru.akvine.cubiq.enums.UserState;
import ru.akvine.cubiq.exceptions.SerializeResponseException;

import java.util.Set;

public interface View {

    String toResponse(Object arg);

    Set<Class<?>> getSupportsOnly() throws SerializeResponseException;

    UserState getState();
}
