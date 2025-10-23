class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        int i=0,j=nums.size()-1;
        int sum;
        vector<int > v;
        unordered_map<int , int  > mp;
        while(i<=j){
            sum=target-nums[i];
            //cout<<sum<<endl;
            if(mp.find(sum)!=mp.end()){
                v.push_back(mp[sum]);
                v.push_back(i);return v;
            }
            mp[nums[i]]=i;
            i++;
        }
        return v;
    }
};
