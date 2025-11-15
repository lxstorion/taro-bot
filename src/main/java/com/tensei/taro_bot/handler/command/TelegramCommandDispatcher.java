package com.tensei.taro_bot.handler.command;

import com.tensei.taro_bot.exception.CommandNotSupportedException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TelegramCommandDispatcher {

    private final List<CommandHandler> commandHandlers;

    public List<PartialBotApiMethod<?>> dispatch(Update update) throws TelegramApiException {

        String command = update.getMessage().getText();

        Optional<CommandHandler> suitableHandler = commandHandlers.stream()
                .filter(handler -> handler.getSupportedCommand().equals(command))
                .findAny();

        return suitableHandler.orElseThrow(() -> new CommandNotSupportedException("Unknown command: " + command))
                .handle(update);

    }

}
