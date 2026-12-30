class Solution {

    public String encode(List<String> strs) {
        return strs.stream().map(s -> s.length() + "#" + s).collect(Collectors.joining());
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        boolean isStart = true;
        String countStr = "";
        String item = "";
        int count = 0;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(isStart){
                if(ch == '#'){
                    isStart = false;
                    count = Integer.parseInt(countStr);
                    if(count == 0){
                        list.add("");
                        isStart = true;
                    }
                    countStr = "";
                } else {
                    countStr += ch;
                }
            } else {
                item += ch;
                count--;
                if(count == 0){
                    list.add(item);
                    item = "";
                    isStart = true;
                }
            }
        }
        return list;
    }
}
