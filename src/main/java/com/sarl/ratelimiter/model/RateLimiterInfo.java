package com.sarl.ratelimiter.model;
import java.time.LocalTime;

public class RateLimiterInfo {
		private int count;
		private LocalTime windowStart;
		// window can be one minute long so need to be reset after every minute
		public LocalTime getWindowStart() {
		    if (this.windowStart == null) {
		        this.windowStart = LocalTime.now();
		    }
		    return this.windowStart;
		}

		public void setWindowStart(LocalTime windowStart) {
			this.windowStart = windowStart;
		}
		public int getCount() {
			return count;
		}
		public void setCount(int count) {
			this.count = count;
		}
		
}
