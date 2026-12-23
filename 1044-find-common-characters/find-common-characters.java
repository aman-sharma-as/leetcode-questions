class Solution {
    public List<String> commonChars(String[] words) {
        int[] frequency = new int[26];
        int[] minFrequency = new int[26];
        List<String> result = new ArrayList<>();

        Arrays.fill(minFrequency, 1000);

        for(int i = 0; i < words.length; i++){
            Arrays.fill(frequency, 0);
            int length = words[i].length();
            for(int j = 0; j < length; j++){
                int ch = words[i].charAt(j) - 'a';
                frequency[ch]++;
            }

            for(int j = 0; j < 26; j++){
                if(frequency[j] < minFrequency[j])
                    minFrequency[j] = frequency[j];
            }
        }

        for(int i = 0; i < 26; i++){
            if(minFrequency[i] != 1000){
                char temp = (char)('a'+i);
                String ch = String.valueOf(temp);
                for(int j = 0; j < minFrequency[i]; j++){
                    result.add(ch);
                }
            }
        }

        return result;
    }
}