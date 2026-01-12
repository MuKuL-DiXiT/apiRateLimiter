package com.sarl.ratelimiter.service;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;


import org.springframework.stereotype.Component;
import com.sarl.ratelimiter.model.RateLimiterInfo;
import java.time.LocalTime;

@Component
public class RateLimiterService {
	//LocalTime can give seconds in negative around midnight so cannot be used in production or needs to be fixed.
	int globalLimit = 5;
	int personalLimit = 2;
	public RateLimiterInfo Global = new RateLimiterInfo();
	Map <String, RateLimiterInfo> map = new HashMap<>();
	public boolean globalCheck() {
		LocalTime windowStart = Global.getWindowStart();
		LocalTime now = LocalTime.now();
		long secondsDiff = ChronoUnit.SECONDS.between(windowStart, now);
		if (secondsDiff > 60) {
			Global.setCount(0);
			Global.setWindowStart(now);
		}
		else {
			if(Global.getCount() >= globalLimit) {
				return false;
			}
		}
		Global.setCount(Global.getCount()+1);
		return true;
	}
	public boolean personalCheck(String id) {
		RateLimiterInfo userInfo = map.get(id);

	    // First request from this user
	    if (userInfo == null) {
	        userInfo = new RateLimiterInfo();
	        userInfo.setCount(1);
	        userInfo.setWindowStart(LocalTime.now());
	        map.put(id, userInfo);
	        return true;
	    }

	    LocalTime windowStart = userInfo.getWindowStart();
	    LocalTime now = LocalTime.now();

	    long secondsDiff = ChronoUnit.SECONDS.between(windowStart, now);

	    if (secondsDiff > 60) {
	        userInfo.setCount(0);
	        userInfo.setWindowStart(now);
	    } else {
	        if (userInfo.getCount() >= personalLimit) {
	            return false;
	        }
	    }

	    userInfo.setCount(userInfo.getCount() + 1);
	    return true;
	}
}
