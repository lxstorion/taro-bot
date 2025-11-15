package com.tensei.taro_bot.handler.command;

import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;

public interface CommandHandler {

    List<PartialBotApiMethod<?>> handle(Update update) throws TelegramApiException;

    String getSupportedCommand();

}
