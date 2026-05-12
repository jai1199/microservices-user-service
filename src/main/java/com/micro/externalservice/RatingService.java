package com.micro.externalservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.micro.external.Rating;

@FeignClient(name = "RATING",url = "http://localhost:8083"  )
public interface RatingService 
{
	@GetMapping("/rating/{ratingid}")
   Rating getRating(@PathVariable("ratingid") String ratingid);
}
