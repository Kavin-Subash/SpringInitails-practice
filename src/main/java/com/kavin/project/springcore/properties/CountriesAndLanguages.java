package com.kavin.project.springcore.properties;

import java.util.Properties;

public class CountriesAndLanguages {
	private Properties countiresAndLangs;

	public Properties getCountiresAndLangs() {
		return countiresAndLangs;
	}

	public void setCountiresAndLangs(Properties countiresAndLangs) {
		this.countiresAndLangs = countiresAndLangs;
	}

	@Override
	public String toString() {
		return "CountriesAndLanguages [countiresAndLangs=" + countiresAndLangs + "]";
	}
	
	
	
}
