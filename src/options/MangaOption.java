package options;

import java.util.Arrays;
import java.util.List;

import commands.Command;
import commands.SearchCommand;
import service.MangaService;

public class MangaOption implements Option{

	private List<String> args;
	private MangaService mangaService;

	public MangaOption(List<String> args) {
		this.args = args;
	}

	@Override
	public void use() {
		mangaService = new MangaService();
		manageCommand(args);
	}

	private void manageCommand(List<String> args) {

		if (args.size() == 0) {
			System.out.println("Por favor, introduce un comando (ej: search, info).");
			return;
		}

		String commandName = args.get(0);

		List<String> remainingArgs = args.subList(1, args.size());

		Command command;


		switch (commandName) {
			case "search": {
				command = new SearchCommand();
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + commandName);
		}

		command.execute(remainingArgs);
	}

}
