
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
        while (i < str.length()) {
            int delimiter = str.indexOf('#', i);
            int number = Integer.parseInt(str.substring(i, delimiter));

            int start = delimiter + 1;
            int end = start + number;

            result.add(str.substring(start, end));

            i = end;
        }
        return result;
    }

}
