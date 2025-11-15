package com.tensei.taro_bot.handler.command.impl;

import com.tensei.taro_bot.handler.command.CommandHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@RequiredArgsConstructor
public class StartCommandHandler implements CommandHandler {

    @Value("classpath:messages/start.txt")
    private Resource messageResource;
    @Value("classpath:img/start.jpg")
    private Resource imageResource;

    @Override
    public List<PartialBotApiMethod<?>> handle(Update update) throws TelegramApiException {

        var image = loadStartImage();
        var message = loadStartMessage();

        SendPhoto sendPhoto = SendPhoto.builder()
                .chatId(update.getMessage().getChatId())
                .photo(image)
                .caption(message)
                .build();

        return List.of(sendPhoto);

    }

    @Override
    public String getSupportedCommand() {
        return "/start";
    }

    private String loadStartMessage() throws TelegramApiException {
        try {
            return messageResource.getContentAsString(StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new TelegramApiException("Could not load start message", e);
        }
    }

    private InputFile loadStartImage() throws TelegramApiException {
        try {
            return new InputFile(imageResource.getInputStream(), imageResource.getFilename());
        } catch (IOException e) {
            throw new TelegramApiException("Cannot load suitable image", e);
        }
    }
}
