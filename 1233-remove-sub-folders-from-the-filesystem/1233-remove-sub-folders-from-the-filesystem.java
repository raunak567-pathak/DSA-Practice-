class Solution {
    public List<String> removeSubfolders(String[] folder) {
        
        List<String> list = new ArrayList<>() ;
        Set<String> set = new HashSet<>(Arrays.asList(folder));

        for(String s : folder){

            list.add(s);

            for(int i = 0 ; i < s.length() ; i++){

                if(s.charAt(i) == '/' && set.contains(s.substring(0 , i))){

                    list.remove(list.size() - 1);
                    break;
                }
            }
        }
        return list ;
    }
}