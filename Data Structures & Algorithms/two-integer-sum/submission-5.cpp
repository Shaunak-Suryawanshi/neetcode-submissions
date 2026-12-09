class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {

        unordered_map<int , int > box;

        for(int i=0 ; i<nums.size() ; i++){

            int diff = target - nums[i];

            if(box.find(diff) != box.end()){

                return {box[diff] , i};
            }

            box.insert({nums[i] , i});
        }

        return {};
        
    }
};
