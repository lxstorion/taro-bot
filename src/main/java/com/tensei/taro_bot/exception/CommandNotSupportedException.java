package com.tensei.taro_bot.exception;

import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class CommandNotSupportedException extends TelegramApiException {
    public CommandNotSupportedException(String message) {
        super(message);
    }
}
