package options;

import java.util.List;

public class ConfigOption implements Option {

	private List<String> args;

	public ConfigOption(List<String> args) {
		this.args = args;
	}

	@Override
	public void use() {
		System.out.println("ConfigOption");
	}

}
