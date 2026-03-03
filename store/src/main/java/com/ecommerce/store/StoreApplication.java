package com.ecommerce.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(StoreApplication.class, args);
	}

	@EventListener({ ApplicationReadyEvent.class })
	public void applicationReadyEvent() {
		System.out.println("Application started... launching browser now");
		String url = "http://localhost:8080";

		try {
			// Try the standard Java Desktop API first
			if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
				Desktop.getDesktop().browse(new URI(url));
			} else {
				// Fallback for different operating systems
				String os = System.getProperty("os.name").toLowerCase();
				if (os.contains("win")) {
					Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + url);
				} else if (os.contains("mac")) {
					Runtime.getRuntime().exec("open " + url);
				} else if (os.contains("nix") || os.contains("nux")) {
					String[] browsers = { "xdg-open", "google-chrome", "firefox", "mozilla", "epiphany", "konqueror",
							"netscape", "opera", "links", "lynx" };
					for (String browser : browsers) {
						if (Runtime.getRuntime().exec(new String[] { "which", browser }).waitFor() == 0) {
							Runtime.getRuntime().exec(new String[] { browser, url });
							break;
						}
					}
				}
			}
		} catch (IOException | URISyntaxException | InterruptedException e) {
			System.err.println("Failed to automatically open browser: " + e.getMessage());
		}
	}

}
