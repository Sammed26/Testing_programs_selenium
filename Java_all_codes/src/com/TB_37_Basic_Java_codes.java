package com;

public class TB_37_Basic_Java_codes {

	public static void main(String args[])
	{
		/*
		 	****
		 	****
		 	****	n = 4
		 	****
		 */
		/*
		for(int i = 1; i<=5; i++)
		{
			for(int j = 1; j<=5; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		*/
		
		/* 
		   Given a string and a character find out how many times that particular character 
		 	appeared in that string. 
		 	i.e you have to count the occurrance of character in that string
		 		   01234....
		 	str = "abacadsnsdfsaakda"
		 	char = a
		 	ans = 6
		 
		 */
		/*
		String str = "abacadsnsdfsaakda";
		char ch = 'a';
		int count_of_ch = 0;
		for(int i = 0; i<str.length(); i++)
		{
			if(str.charAt(i) == ch)
			{
				count_of_ch++;
			}
		}
		System.out.println("character " + ch + " appeared " + count_of_ch + " times in " + str);
		
		*/
		
		
		/*
		  print all the even numbers from array
		  arr = [2, 1, 3, 4, 56, 67, 7]
		  ans = 2 4 56
		  
		 */
		/*
		int arr[] = {2, 1, 3, 4, 56, 67, 7};
		for(int i = 0; i<arr.length; i++)
		{
			int num = arr[i];
			if(num % 2 != 1)
			{
				System.out.print(num + "  ");
			}
			
		}
		
		*/
		
		
		// reverse an array
		/*
		int arr[] = {2, 34, 5, 22, 4, 7};
		int rev_arr[] = new int[arr.length];
		int rev_arr_ind = 0;
		for(int i = arr.length - 1; i >= 0; i--)
		{
			rev_arr[rev_arr_ind] = arr[i];
			rev_arr_ind++;
//			System.out.print(arr[i] + " ");
		}
		for(int i = 0; i<rev_arr.length; i++)
		{
			System.out.print(rev_arr[i] + " ");
		}
		
		*/
		
		/*
		int arr[] = {1, 24, 6, 13, 5, 6,4};
		for(int i = 0; i<arr.length/2; i++)
		{
			int temp = arr[i];
			arr[i] = arr[arr.length - i - 1];
			arr[arr.length - i - 1] = temp;
		}
		
		for(int i = 0; i<arr.length; i++)
		{
			System.out.print(arr[i] + " ");
		}
		
		*/
		
		
		
		
		// reverse number
		int num = 126;
		int reverse = 0;
		while(num > 0)
		{
			int digit = num % 10;
//			System.out.print(digit + " ");
			reverse = reverse * 10 + digit;
			num = num / 10;
		}
		System.out.println("reverse = " + reverse);
		
		
	}
	
	
}
