
class Solution {

        public String encode(List<String> strs) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String str : strs) {
            stringBuilder.append(str.length()).append("#").append(str);
        }
        return stringBuilder.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        StringBuilder sb = new StringBuilder();
        while (i < str.length()) {
            var currChar = str.charAt(i);
            if (currChar == '#') {
                var nextIndice = i+1;
                var numChar = Integer.parseInt(sb.toString());
                var slicedString = str.substring(nextIndice, nextIndice+numChar);
                result.add(slicedString);
                i = nextIndice+numChar;
                sb = new StringBuilder();
            } else {
                sb.append(currChar);
                i++;
            }
        }
        return result;
    }

}
