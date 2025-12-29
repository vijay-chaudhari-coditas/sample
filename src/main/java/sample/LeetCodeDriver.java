//package sample;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.Map;
//import java.util.Queue;
//import java.util.Set;
//import java.util.Stack;
//
//import org.apache.commons.io.filefilter.AndFileFilter;
//
//
//import jnr.ffi.Struct.int16_t;
//import jnr.ffi.Struct.intptr_t;
//import jnr.ffi.Struct.key_t;
//import jnr.ffi.Struct.ssize_t;
//
//public class LeetCodeDriver {
////    public static int maxArea(int[] height) {
////		int res = 0;
////		int left = 0;
////		int right = height.length-1;
////		
////		while(left < right) {
////			int area = Math.min(height[left], height[right]) * (right-left);
////			res = Math.max(area, res);
////			if(height[left] < height[right]) {
////				left++;
////			}
////			else {
////				right--;
////			}
////		}
////    	return res;
////    }
////    
////    public static int solve(int[] arr) {
////    	int res = 0, max = Integer.MIN_VALUE, count = 1;
////    	Arrays.sort(arr);
////    	for(int i=0; i<arr.length-1; i++) {
////    		if(arr[i] == arr[i+1]) {
////    			count++;
////    		} else {
////    			if(count % 2 == 0 && max <= count) {
////    				res = arr[i];
////    				max = count;
////    			}
////    			count=1;
////    		}
////    	}
////    	return res;
////    }
////    
////    public static boolean binarySearch(int[] arr, int x) {
////    	int l=0, r = arr.length-1, mid = 0;
////    	while(l < r) {
////    		mid = (l+r)/2;
////    		if(arr[mid] == x) return true;
////    		if(arr[mid] > x) {
////    			r = mid - 1;
////    		}
////    		else {
////    			l = mid + 1;
////    		}
////    	}
////    	return false;
////    }
//	
//	//[4,0,1,-2,3]= -> [4,5,1,-2,1]
////	public static void solve(int[] a) {
////		int[] b = new int[a.length];
////		for(int i=0; i<a.length; i++) {
////			if(i == 0) {
////				b[i] = a[i] + a[i+1]; 
////			} else if(i == a.length-1) {
////				b[i] = a[i-1] + a[i]; 
////			} else {
////				b[i] = a[i-1] + a[i] + a[i+1];  
////			}
////		}
////		for(int i:b) {
////			System.out.print(i + " ");
////		}
////	}
//
//	// "010" -> "amazing" -> 2
//	private static boolean isMatch(String pattern, String str) {
//		if(pattern.length() != str.length()) return false;
//		for(int i=0; i<pattern.length(); i++) {
//			if(pattern.charAt(i) == '0' && "aeiou".contains(""+str.charAt(i))) {
//				continue;
//			}
//			else if(pattern.charAt(i) == '1' && !"aeiou".contains(""+str.charAt(i))) {
//				continue;
//			}
//			else return false;
//		}
//		return true;
//	}
//	
////	public static int solve(String pattern, String str) {
////		int i = 0;
////		int count = 0;
////		while(i<str.length()) {
////			String subString;
////			if(i+pattern.length() >= str.length()) {
////				subString = str.substring(i);
////			}
////			else {
////				subString = str.substring(i, i+pattern.length());
////			}
////			if(isMatch(pattern, subString)) {
////				count ++;
////			}
////			i++;
////		}
////		return count;
////	}
//	
//	public static void solve(int[] arr, int sum) {
//		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
//		for(int i=0; i<arr.length; i++) {
//			int target = sum - arr[i];
//			if(map.containsKey(target)) {
//				System.out.println(target + " " + arr[i]);
//			}
//			else {
//				map.put(arr[i], target);
//			}
////			System.out.println(target + " " + map);
//		}
//	}
//	
//	//[2,7,1,4,1,8,1] -> [1]
//    public static int lastStoneWeight(int[] stones) {
//    	if(stones.length==1) return stones[0];
//    	for(int i=0; i<stones.length; i++) {
//    		int firstMax = 0, secondMax = 0;
//    		int m=1, n=1;
//    		for(int j=0;j<stones.length; j++) {
//    			if(stones[j]>firstMax && stones[j]!=0) {
//    				if(firstMax!=0) {
//	    				secondMax=firstMax;
//	    				n=m;
//    				}
//    				firstMax=stones[j];
//    				m=j;
//    			} else if(stones[j]>secondMax && stones[j]!=0) {
//    				secondMax=stones[j];
//    				n=j;
//    			}
//    		}
//    		if(m!=n) {
//    			if(stones[m] == stones[n]) {
//        			stones[m]=0;
//        			stones[n]=0; 
//        		} else if(stones[m]>stones[n]) {
//        			stones[m]-=stones[n];
//        			stones[n]=0;
//        		} else {
//        			stones[n]-=stones[m];
//        			stones[m]=0;
//        		}
//    		}
//    	}
//        for(int st:stones) {
//        	if(st!=0) return st;
//        }
//        return 0;
//    }
//	
//	public static int[] getConcatenation(int[] nums) {
//		int[] res = new int[2*nums.length];
//		int n = nums.length-1;
//		for(int i=0; i<nums.length;i++) {
//			res[i]=nums[i];
//			res[i+n+1]=nums[i];
//		}
//		return res;
//	}
//	
//	public static boolean solve(int[] nums, int start, int end, int score1, int score2, int turn) {
//		if(start <= end) {
//			if(turn%2!=0) {
//				return solve(nums, start+1, end, score1+nums[start], score2,++turn) || solve(nums, start, end-1, score1+nums[end], score2, ++turn);
//			}
//			else {
//				if(nums[start]>=nums[end]) {
//					solve(nums, start+1, end, score1, score2+nums[start], ++turn);
//				}
//				else {
//					solve(nums, start, end-1, score1, score2+nums[end], ++turn);
//				}
//			}
//		}
//		if(score1 >= score2) return true;
//		return false;
//	}
//	
//	public static boolean predictTheWinner(int[] nums) {
//		return solve(nums, 0, nums.length-1, 0, 0, 1);
//    }
//	
//	public static List<String> sortDates(List<String> dates) {
//		String[] datesArray = dates.toArray(new String[0]);
//		Map<String, Integer> map = new HashMap<String, Integer>();
//		map.put("Jan", 1);
//		map.put("Feb", 2);
//		map.put("Mar", 3);
//		map.put("Apr", 4);
//		map.put("May", 5);
//		map.put("Jun", 6);
//		map.put("Jul", 7);
//		map.put("Aug", 8);
//		map.put("Sep", 9);
//		map.put("Oct", 10);
//		map.put("Nov", 11);
//		map.put("Dec", 12);
//		for(int i=0;i<datesArray.length;i++) {
//			for(int j=0;j<datesArray.length;j++) {
//				String[] date1 = datesArray[i].split(" ");
//				String[] date2 = datesArray[j].split(" ");
//				int day1 = Integer.parseInt(date1[0]);
//				int day2 = Integer.parseInt(date2[0]);
//				int month1 = map.get(date1[1]);
//				int month2 = map.get(date2[1]);
//				int year1 = Integer.parseInt(date1[2]);
//				int year2 = Integer.parseInt(date2[2]);
//				if(year2 > year1) {
//					String temp = datesArray[i];
//					datesArray[i] = datesArray[j];
//					datesArray[j] = temp;
//				}
//				else if(year2 == year1){
//					if(month2 > month1) {
//						String temp = datesArray[i];
//						datesArray[i] = datesArray[j];
//						datesArray[j] = temp;
//					}
//					else if(month2 == month1) {
//						if(day2 > day1) {
//							String temp = datesArray[i];
//							datesArray[i] = datesArray[j];
//							datesArray[j] = temp;
//						}
//					}
//				}
//			}
//		}
//		return Arrays.asList(datesArray);
//	}
//	
//	interface Addable {
//		public int add(int a, int b);
//	}
//	
//	public static String reverseStringII(String string) {
//		StringBuilder stringBuilder = new StringBuilder();
//		int low = 0, high = string.length()-1;
//		char[] array = string.toCharArray();
//		while(low < high) {
//			if(array[low] >= 48 && array[low] <= 57) {
//				low ++;
//			}
//			else if (array[high] >= 48 && array[high] <= 57) {
//				high --;
//			}
//			else {
//				char ch = array[low];
//				array[low]=array[high];
//				array[high]=ch;
//				low++;
//				high--;
//			}
//		}
//		for(char ch: array) {
//			stringBuilder.append(ch);
//		}
//		return stringBuilder.toString();
//	}
//	
////	static int findMissing(int[] arr) {
////		int sum = 0, expectedSum = 0, n = arr.length;
////		for(int i:arr) {
////			sum+=i;
////		}
////		expectedSum = n*(n+1)/2;
////		return e
////	}
//    
//    public static String defangIPaddr(String address) {
//    	StringBuilder stringBuilder = new StringBuilder();
//        for(char ch:address.toCharArray()) {
//        	if(ch >= 48 && ch <= 57) {
//        		stringBuilder.append(ch);
//        	}
//        	else {
//        		stringBuilder.append("[.]");
//        	}
//        }
//        return stringBuilder.toString();
//    }
//	
//    public static List<String> staticfindAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
//        List<String> result = new ArrayList<>();
//    	Set<String> suppliesSet = new HashSet<String>();
//    	Queue<Integer> recipeQueue = new LinkedList<>();
//    	for(String supply:supplies) {
//    		suppliesSet.add(supply);
//    	}
//    	for(int i=0; i<recipes.length;i++) {
//    		recipeQueue.offer(i);
//    	}
//    	int prevSize = suppliesSet.size()-1;
//    	while(suppliesSet.size() > prevSize) {
//    		prevSize = suppliesSet.size();
//    		mid:
//    		for(int sz=recipeQueue.size();sz>0;--sz) {
//    			int i=recipeQueue.poll();
//    			for(String ing: ingredients.get(i)) {
//    				if(!suppliesSet.contains(ing)) {
//    					recipeQueue.offer(i);
//    					continue mid;
//    				}
//    			}
//    			suppliesSet.add(recipes[i]);
//    			result.add(recipes[i]);
//    		}
//    	}
//    	return result;
//    }
//    
//    public static boolean canMake(String recipe, Map<String, List<String>>map, List<String> ingredients, Set<String> supplies) {
//        for(String ingredient:ingredients) {
//        	if(!supplies.contains(ingredient)) {
//        		if(map.containsKey(ingredient) && canMake(ingredient, map, map.get(ingredient), supplies)) {
//        			supplies.add(recipe);
//        			return true;
//        		}
//        		return false;
//        	}
//        }
//        return true;
//    }
//    
//    /*
//     * 	Input: 	recipes = ["sandwich","bread"]
//     * 			ingredients = [["bread","meat"],["yeast","flour"]]
//     * 			supplies = ["yeast","flour","meat"]
//	 *	Output: ["bread","sandwich"]
//     */
//    
//    public static int maximumGap(int[] nums) {
//    	if(nums.length < 2) return 0;
//        Arrays.sort(nums);
//        int maxDiff = Integer.MIN_VALUE;
//        for(int i=0;i<nums.length-1;i++) {
//        	maxDiff = Math.max(maxDiff, nums[i+1] - nums[i]);
//        }
//        return maxDiff;
//    }
//    
//    public static String findMostNumberPresent(int[] arr) {
//    	Map<Integer, Integer> map = new HashMap<>();
//    	for(int n: arr) {
//    		int key = n/10;
//    		map.put(key, map.getOrDefault(key, 0)+1);
//    	}
//    	int maxCount = Integer.MIN_VALUE;
//    	int result = 0;
//    	for(int key:map.keySet()) {
//    		if(maxCount <= map.get(key)) {
//    			maxCount = map.get(key);
//    			result = key;
//    		}
//    	}
//    	result *= 10;
//    	return new StringBuilder().append(result).append("-").append(result+9).toString();
//    }
//    
//    public static int highestOccuringEvenNumber(int[] arr) {
//    	Arrays.sort(arr);
//    	int count = 1;
//    	int maxCount = Integer.MIN_VALUE;
//    	int result = arr[0];
//    	for(int i=0;i<arr.length-1;i++) {
//    		if(arr[i]==arr[i+1] && arr[i]%2==0) {
//    			count++;
//    			if(maxCount <= count) {
//    				maxCount = count;
//    				result = arr[i];
//    			}
//    		}
//    		else {
//    			count = 1;
//    		}
//    	}
//    	return result;
//    }
//    
//    public static int splitForAddition(int[] arr) {
//    	int sum = 0;
//    	for(int n:arr) {
//    		sum+=n;
//    	}
//    	int leftSum = 0;
//    	for(int i=0;i<arr.length;i++) {
//    		if(i>0) {
//    			leftSum += arr[i-1];
//    		}
//    		if(leftSum == sum - leftSum-arr[i]) return i;
//    	}
//    	return -1;
//    } 
//    
//    public static void solve(int no) {
//    	int temp = no;
//    	int flag = 1;
//    	System.out.print(no + " ");
//    	do {
//    		if(temp > 0 && flag == 1) {
//    			temp-=5;
//    		}
//    		else {
//    			temp+=5;
//    			flag = 0;
//    		}
//    		System.out.print(temp + " ");
//    	} while(temp != no);
//    }
//    
//    public static void shiftArray(int i, int[] arr, int last) {
//    	for(int j=i;j<last-1;j++) {
//    		arr[j] = arr[j+1];
//    	}
//    }
//    
//    public static void removeDuplicate(int[] arr) {
//    	Arrays.sort(arr);
//    	int size = arr.length-1;
//    	int i=0;
//    	while(i<arr.length-1) {
//    		int j = i;
//    		while(arr[j] == arr[j+1]) {
//    			shiftArray(j+1, arr, size);
//    			size--;
//    			j++;
//    		}
//    		i++;
//    	}
//    	for(int n:arr) {
//    		System.out.print(n + " ");
//    	}
//    }
//    
//    public static String gcdOfStrings(String str1, String str2) {
//        int len1 = str1.length();
//        int len2 = str2.length();
//        if(len1 == len2 && !str1.equals(str2)) return "";
//        String maxString, minString;
//        int maxLen, minLen;
//        if(len1>=len2) {
//        	maxString = str1;
//        	minString = str2;
//        	maxLen = len1;
//        	minLen = len2;
//        }
//        else {
//        	maxString=str2;
//        	minString=str2;
//        	maxLen = len2;
//        	minLen = len1;
//        }
//        
//        StringBuilder stringBuilder = new StringBuilder();
//        int index = 0;
//        for(index=minLen;index<=maxLen-minLen;index+=minLen) {
//        	if(!maxString.substring(index,index+minLen).equals(minString)) {
//        		break;
//        	}
//        }
//        if(index == maxLen) return minString;
//        for(int i=0;i<minLen;i++) {
//        	if(minString.charAt(i) == maxString.charAt(i)) {
//        		if(stringBuilder.length()!=0 && stringBuilder.charAt(0) == minString.charAt(i)) {
//        			if(minString.substring(i,i+stringBuilder.length()).equals(stringBuilder.toString())
//        					&& maxString.substring(i,i+stringBuilder.length()).equals(stringBuilder.toString())) {
//        				return stringBuilder.toString();
//        			}
//        		}
//        		stringBuilder.append(minString.charAt(i));
//        	}
//        	else {
//        		return "";
//        	}
//        }
//        index = minLen;
//        while(index < maxLen) {
//        	if(index+minLen <= maxLen) {
//        		if(maxString.substring(index,index+minLen).equals(stringBuilder.toString())) {
//        			index+=minLen;
//        			continue;
//        		}
//        		else {
//        			return "";
//        		}
//        	}
//        	else {
//        		return "";
//        	}
//        }
//        return stringBuilder.toString();
//    }
//    public static int strStr(String haystack, String needle) {
//        if(haystack.length() < needle.length()) return -1;
//        if(haystack.equals(needle)) return 0;
//        for(int i=0; i+needle.length()<=haystack.length(); i++) {
//            if(haystack.substring(i,i+needle.length()).equals(needle)) return i;
//        }
//        return -1;
//    }
//
//    public static int[] productExceptSelf(int[] nums) {
//        int[] res = new int[nums.length];
//        int p = 1;
//        boolean containsZero = false;
//        for(int n:nums) {
//            if(n!=0) p*=n;
//            else containsZero = true;
//        }
//        if(containsZero) {
//            for(int i=0;i<nums.length;i++) {
//                if(nums[i]==0) res[i]=p;
//                else res[i]=0;  
//            }
//        } else {
//            for(int i=0;i<nums.length;i++) {
//                res[i] = p/nums[i];
//            }
//        }
//        return res;
//    }
//    
//    static boolean isHigherPrecedence(String op1, String op2) {
//        if((op2.equals("+") || op2.equals("-")) && (op1.equals("/") || (op1.equals("*")))) return false;
//        return true;
//    }
//    
//    static int performOperation(String op, int x, int y) {
//    	if(op.equals("+")) return x + y;
//    	if(op.equals("-")) return x - y;
//    	if(op.equals("*")) return x * y;
//    	return x / y;
//    }
//    static int evalRPN(String[] tokens) {
//	    Stack<Integer> operands = new Stack<Integer>();
//	    Stack<String> operator = new Stack<String>(); 
//	    for(String op: tokens) {
//	        if("+-/*".contains(op)) {
//	            if(operator.isEmpty()) operator.add(op);
//	            else if(isHigherPrecedence(op, operator.peek())) {
//	            	operator.add(op);
//	            }
//	            else {
//	            	while(!isHigherPrecedence(op, operator.peek()) && !operator.isEmpty()) {
//	            		int x = operands.pop();
//	            		int y = operands.pop();
//	            		String opr = operator.pop();
//	            		operands.add(performOperation(opr, y, x));
//	            	}
//	            }
//	        } else {
//	            operands.add(Integer.parseInt(op));
//	        }
//	    }
//	    while(operands.size()!=1) {
//	    	int x = operands.pop();
//    		int y = operands.pop();
//    		String opr = operator.pop();
//    		operands.add(performOperation(opr, y, x));
//	    }
//	    return operands.pop();
//    }
//    
//    public static int minSubArrayLen(int target, int[] nums) {
//        int n = nums.length;
//        for(int i=1;i<n;i++) {
//            for(int j=0;j<n;j+=i) {
//            	System.out.print(nums[j]+ " ");
//            }
//            System.out.println();
//        }
//        return 0;
//    }
//    
//    public static int[][] divideArray(int[] nums, int k) {
//        Arrays.sort(nums);
//        List<int[]> res = new ArrayList<>();
//        int[] t = new int[3];
//        t[0] = nums[0];
//        int j=0, i=1;
//        while(i<nums.length) {
//        	if((i+1)%3==0) {
//                if(nums[i] - t[0] > k) return new int[][] {};
//            }
//        	if(nums[i] - t[j] <= k) {
//        		t[j+1]=nums[i];
//        	} else return new int[][] {};
//        	j++;
//        	if((i+1)%3==0) {
//        		res.add(t);
//        		t = new int[3];
//        		j=0;
//        		if(i<nums.length-1) {
//        			i++;
//        			t[j]=nums[i];
//        		}
//        	}
//        	i++;
//        }
//        int[][] result = new int[res.size()][3];
//        int z=0;
//        for(int[] arr:res) {
//        	result[z] = arr;
//        	z++;
//        }
//        return result;
//    }
//    
//    public static int myAtoi(String s) {
//    	s = s.strip();
//    	if(!"-+0123456789".contains(s.charAt(0)+"")) return 0;
//    	StringBuilder stringBuilder = new StringBuilder();
//    	boolean isNegative = false;
//    	if(s.charAt(0)=='-') isNegative = true;
//    	int i=0;
//    	if("+-".contains(s.charAt(0)+"")) i++;
//    	while(s.charAt(i)=='0') i++;
//    	for(char ch: s.substring(i).toCharArray()) {
//    		if(ch >= '0' && ch <= '9') {
//    			stringBuilder.append(ch);
//    		}
//    	}
//    	long res = Long.parseLong(stringBuilder.toString());
//    	if(isNegative) res*=-1;
//    	if(res > Integer.MAX_VALUE) return Integer.MAX_VALUE;
//    	else if(res < Integer.MIN_VALUE) return Integer.MIN_VALUE;
//    	return (int)res;
//    }
//    
//    public static List<Integer> sequentialDigits(int low, int high) {
//    	int cnt = 1;
//    	while(low > 0) {
//    		low = low/10;
//    		if(low > 0) cnt*=10;
//    	}
//    	System.out.println(cnt);
//    	return new ArrayList<>();
//    }
//    
//    public static int firstUniqChar(String s) {
//        int[] frq = new int[26];
//        for(int i=0;i<s.length();i++) {
//            frq[s.charAt(i)%97]++;
//        }
//        for(int i=0;i<s.length();i++) {
//        	if(frq[s.charAt(i)%97]==1) return i;
//        }
//        return -1;
//    }
//    
//    public static void main(String[] args) {
//    	System.out.println(firstUniqChar("aabb"));
//    }
//}
