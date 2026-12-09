class Solution {
public:
    string longestCommonPrefix(vector<string>& strs) {

        char arr[250] = {0};
        string ans ="";
        
        int i=0; // i==4
        for(char c : strs[0]){
           arr[i] = c;
           i++; 
        }

        
        for(string s : strs){
            int j = 0;
            for(char c : s){
                if(c != arr[j]){
                    arr[j] =0;
                    j++;
                }
                else{
                    j++;
                }
            }
            if(j != i){
                arr[j] =0;
            }
        }

        for(int k=0; k<250 ; k++){
            if(arr[k] != 0){
                ans += arr[k];
            }
            else{
                break;
            }
        }
        return ans;
    }
};