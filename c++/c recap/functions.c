//case1: main function will pass arguments to add function and add functin will not return value.
#include<stdio.h>
int  add(int,int);
int main()
{
    int a,b;
    printf("Enter two values: \n");
    scanf("%d,%d" , &a,&b);
    add(a,b);
    return 0;

}

 int add(int a,int b)
 {
    int r=0;
    r = a + b;
    printf("the sum of two values is:  %d \n",r);
 }