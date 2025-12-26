package org.example;

import org.fluentd.logger.FluentLogger;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.HashMap;
import java.util.Map;

public class MyTelegramBot extends TelegramLongPollingBot {

    private static FluentLogger LOG = FluentLogger.getLogger("app", "127.0.0.1", 24224);

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {

            String username = update.getMessage().getFrom().getUserName();
            String text = update.getMessage().getText();
            Long userId = update.getMessage().getFrom().getId();

            System.out.println("Отримано повідомлення: " + text);

            Map<String, Object> data = new HashMap<>();
            data.put("UserId", userId);
            data.put("UserName", username);
            data.put("Message", text);
            data.put("Platform", "Telegram");

            LOG.log("UserData", data);
        }
    }

    @Override
    public String getBotUsername() {
        return "tristlab3_bot";
    }

    @Override
    public String getBotToken() {
        return "8495285229:AAG5useQXLPm4p37jL-Q6wCIZIh7q24_YJ0";
    }
}