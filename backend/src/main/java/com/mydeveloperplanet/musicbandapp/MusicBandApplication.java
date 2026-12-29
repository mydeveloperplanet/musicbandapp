package com.mydeveloperplanet.musicbandapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MusicBandApplication {

	public static void main(String[] args) {
		SpringApplication.run(MusicBandApplication.class, args);
	}

}
