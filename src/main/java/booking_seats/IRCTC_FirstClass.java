package booking_seats;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class IRCTC_FirstClass
{
	@GetMapping("/check")
	public String status()
	{
		System.out.println("Fisrt Classs");
		System.out.println("Second Class");
		return"done";
	}

}
