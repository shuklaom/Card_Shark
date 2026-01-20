package Experiments.Brent.restController;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class RestControllerTest
{
	private static final String template = "Hello, %s!";
	private Greeting[] greetings = new Greeting[10000];

	public static void main(String[] args)
	{
		SpringApplication.run(RestControllerTest.class, args);
	}

	@GetMapping("/greeting/{GreetingId}")
	public Greeting greeting(@PathVariable Integer GreetingId)
	{
		return greetings[GreetingId.intValue()];
	}

	@PostMapping("/greeting")
	public Greeting addGreeting(@RequestBody String name)
	{
		Greeting temp = new Greeting( AvailableId(), String.format(template, name));
		greetings[(int) temp.getId()] = temp;
		return temp;
	}
	
	@PostMapping("/greeting/path")
	public Greeting addGreetingPath(@RequestParam(value = "name", defaultValue = "World") String name)
	{
		Greeting temp = new Greeting( AvailableId(), String.format(template, name));
		greetings[(int) temp.getId()] = temp;
		return temp;
	}
	
	private int AvailableId() 
	{
		for(int x = 0; x < greetings.length; x++) 
		{
			if (greetings[x] == null) 
			{
				return x;
			}
		}
		return -1;
	}

	@PutMapping("/greeting/{GreetingId}")
	public Greeting addGreetingId(@PathVariable Integer GreetingId,
			@RequestBody String name)
	{
		Greeting temp = new Greeting(GreetingId, String.format(template, name));
		greetings[(int) temp.getId()] = temp;
		return temp;
	}

	@DeleteMapping("/greeting/{GreetingId}")
	public void deleteGreeting(@PathVariable Integer GreetingId)
	{
		greetings[GreetingId.intValue()] = null;
	}

	private class Greeting
	{
		private final long id;
		private final String content;

		public Greeting(long id, String content)
		{
			this.id = id;
			this.content = content;
		}

		public long getId()
		{
			return id;
		}

		public String getContent()
		{
			return content;
		}
	}

}
