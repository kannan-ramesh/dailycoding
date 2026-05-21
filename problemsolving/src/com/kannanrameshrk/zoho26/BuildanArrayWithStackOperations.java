package com.kannanrameshrk.zoho26;

import java.util.ArrayList;
import java.util.List;

public class BuildanArrayWithStackOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] target = {1,2,3};
		int n = 3;
		System.out.println(buildArray(target,n));
		//Output: ["Push","Push","Pop","Push"]
	}
	public static List<String> buildArray(int[] target, int n) {
        List<String> list=new ArrayList<>();
        int j=0;

        for(int i=1;i<=n && j<target.length;){
            if(target[j]==i){
                list.add("Push");
                j++;
            }else{
            	list.add("push");
                list.add("Pop");
            }
            i++;
        }
        return list;
    }

}
