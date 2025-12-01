package com.example.cricket;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "")
@PropertySource("classpath:player.properties")
public class PlayerConfig {

    private int playerId;
    private  String playerName;
    private int yearsNumber;
    private String teamName;


    // Getters & Setters
    public int getPlayerId() { return playerId; }
    public void setPlayerId(int playerId) { this.playerId = playerId; }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public int getYearsNumber() { return yearsNumber; }
    public void setYearsNumber(int yearsNumber) { this.yearsNumber = yearsNumber; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }
}
