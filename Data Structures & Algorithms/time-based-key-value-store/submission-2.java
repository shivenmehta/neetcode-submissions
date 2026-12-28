class TimeMap {

    private Map<String, ArrayList<Integer>> timeStamps;
    private Map<String, ArrayList<String>> values;

    public TimeMap() {
        timeStamps = new HashMap<>();
        values = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!timeStamps.containsKey(key)) {
            ArrayList<Integer> newTimeStampArray = new ArrayList<>();
            ArrayList<String> newValuesArray = new ArrayList<>();

            newTimeStampArray.add(timestamp);
            newValuesArray.add(value);

            timeStamps.put(key, newTimeStampArray);
            values.put(key, newValuesArray);
        } else {
            ArrayList<Integer> currentTimeStampArray = timeStamps.get(key);
            ArrayList<String> currentValuesArray = values.get(key);

            currentTimeStampArray.add(timestamp);
            currentValuesArray.add(value);

            timeStamps.put(key, currentTimeStampArray);
            values.put(key, currentValuesArray);
        }
    }
    
    public String get(String key, int timestamp) {
        List<Integer> timeStampArray = timeStamps.get(key);
        List<String> valueArray = values.get(key);

        if (!timeStamps.containsKey(key)) { //Check if the hashmap contains the key
            return "";
        }
        if (timeStampArray.get(0) > timestamp) { //Check if the timestamp is invalid
            return "";
        }

        //Run Binary Search on timestamps array
        int left = 0;
        int right = timeStampArray.size() - 1;
        int middle = 0;

        while (left <= right) {
            middle = (left + right) / 2;
            
            if (timeStampArray.get(middle) == timestamp) {
                return valueArray.get(middle);
            } else if (timeStampArray.get(middle) < timestamp) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        if (timeStampArray.get(middle) < timestamp) {
            return valueArray.get(middle);
        } else {
            return valueArray.get(middle - 1);
        }
        
    }
}
