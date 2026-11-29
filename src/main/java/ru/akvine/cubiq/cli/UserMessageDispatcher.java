package ru.akvine.cubiq.cli;

/**
 * Получает на вход сообщение от пользователя и распределяет его по нужным обработчикам
 */
public interface UserMessageDispatcher {
    String doDispatch(String prompt);
}
