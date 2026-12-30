class Solution {
public:
    string kthDistinct(vector<string>& nums, int k) {
        int n = nums.size();
        string temp ="";
        map<string , int>mpp;
        for(int i =0; i<n ; i++){
            mpp[nums[i]]++;
        }
        int count =0;
        for(int i =0; i<n; i++){
            if(mpp[nums[i]] == 1){
                count++;
                if(count ==k){
                    return nums[i];
                }
            }
        }
        return "";
    }
};