class TimeMap {
    HashMap<String,List<Integer>> timestamps;
    HashMap<String,List<String>> values;

    public TimeMap() 
    {
        timestamps=new HashMap<>();
        values=new HashMap<>();

    }
    
    public void set(String key, String value, int timestamp) 
    {
        if(timestamps.containsKey(key) && values.containsKey(key))
        {
            timestamps.get(key).add(timestamp);
            values.get(key).add(value);
        }
        
        else
        {
            List<Integer> t=new ArrayList<>();
            t.add(timestamp);
            timestamps.put(key,t);
            List<String> s=new ArrayList<>();
            s.add(value);
            values.put(key,s);
        }
        
        
    }
    
    public String get(String key, int timestamp) 
    {
        if(!timestamps.containsKey(key))
        {
            return "";
        }
        int ans=-1;
        List<Integer> t=timestamps.get(key);
        
        int low=0;
        int high=t.size()-1;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(t.get(mid)<=timestamp)
            {
                ans=mid;
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
        if(ans==-1)
        {
            return "";
        }
        else
        {
            return values.get(key).get(ans);
        }

        
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */