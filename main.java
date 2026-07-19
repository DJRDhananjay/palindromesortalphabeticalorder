import java.util.*;
public class Main
{
	public static void main(String[] args) {
		String str="baabcbdj";
		ArrayList<String>list=new ArrayList();
		for(int i=0;i<str.length();i++){
		    for(int j=i+1;j<str.length();j++){
		        int left=i;
		        int right=j;
		        boolean flag=true;
		        while(left<right){
		            if(str.charAt(left)!=str.charAt(right)){
		                flag=false;
		                break;
		            }
		            left++;
		            right--;
		        }
		        if(flag){
		            String temp="";
		            for(int k=i;k<=j;k++){
		                temp=temp+str.charAt(k);
		            }
		            list.add(temp);
		        }
		    }
		}
			for(int i=0;i<list.size();i++){
		    for(int j=i+1;j<list.size();j++){
		        boolean swap=false;
		        String first=list.get(i);
		        String second=list.get(j);
		        if(first.length()>second.length()){
		            swap=true;
		            }else if(first.length()==second.length()){
		            for(int k=0;k<first.length();k++){
		            if(first.charAt(k)>second.charAt(k)){
		                swap=true;
		                break;
		            }else if(first.charAt(k)<second.charAt(k)){
		                break;
		            }
		        }
		        }
		        if(swap){
		            String temp=list.get(i);
		            list.set(i,list.get(j));
		            list.set(j,temp);
		        }
		    }
		}
		 System.out.print(list);
		    }
		}
		
		    
