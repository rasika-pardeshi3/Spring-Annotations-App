package org.techhub;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.sterotype.Component;
@Component("p")
public class Player {
	@Value("1")
	private int id;
	@Value("Ram")
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRun() {
		return run;
	}
	public void setRun(int run)
	{
		this.run=run;
	}
	@Value("10000")
	private int run;
	
}
