class Solution {
    public String reverseVowels(String s) {
        int p1=0,p2=s.length()-1;
        char arr[]=s.toCharArray();
        while(p1<p2)
        {
            if((arr[p1]=='a'||arr[p1]=='e'||arr[p1]=='i'||arr[p1]=='o'||arr[p1]=='u'||arr[p1]=='A'||arr[p1]=='E'||arr[p1]=='I'||arr[p1]=='O'||arr[p1]=='U')&&(arr[p2]=='a'||arr[p2]=='e'||arr[p2]=='i'||arr[p2]=='o'||arr[p2]=='u'||arr[p2]=='A'||arr[p2]=='E'||arr[p2]=='I'||arr[p2]=='O'||arr[p2]=='U'))
            {
                char ch=arr[p1];
                arr[p1]=arr[p2];
                arr[p2]=ch;
                p1++;
                p2--;
            }
            else
            {
                if(arr[p1]!='a'&&arr[p1]!='e'&&arr[p1]!='i'&&arr[p1]!='o'&&arr[p1]!='u'&&arr[p1]!='A'&&arr[p1]!='E'&&arr[p1]!='I'&&arr[p1]!='O'&&arr[p1]!='U')
                    p1++;
                if(arr[p2]!='a'&&arr[p2]!='e'&&arr[p2]!='i'&&arr[p2]!='o'&&arr[p2]!='u'&&arr[p2]!='A'&&arr[p2]!='E'&&arr[p2]!='I'&&arr[p2]!='O'&&arr[p2]!='U')
                    p2--;
            }
        
        }
        
        String str=new String(arr);
        return str;
    }
}