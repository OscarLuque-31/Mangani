package core;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import options.ConfigOption;
import options.MangaOption;
import options.Option;
import utils.Helps;

public class Mangani {
	
	// Map with all commands for the CLI
	private static final Map<String, Option> COMMANDS = new HashMap<>();
	
	public static void main(String[] args) {
		
		// If the lenght of args is minor of 1 print helps for user
		if (args.length < 1) {
			Helps.viewHelpMain();	
			return;
		}
		
		// Command used by user
		String commandName = args[0];
		
		List<String> remainingArgs = Arrays.asList(args).subList(1, args.length);

		
		// Map with commands
		COMMANDS.put("manga", new MangaOption(remainingArgs));
		COMMANDS.put("config", new ConfigOption(remainingArgs));
		
		// Option with the command provide for user
		Option option = COMMANDS.get(commandName);
			
		if (option != null) {
			// Use the command if is not null
			option.use();
		} else {
			Helps.viewHelpMain();
		}	
	}
}
