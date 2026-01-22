#include<stdio.h>
int main()
{
    char a[12]="Hello world";
    char*b=&a[3];

    printf("1. %s  \n",&a[2]);
    printf("2. %s \n",a+3);
    printf("3. %c \n",b[0]);
    printf("4. %s \n",(b+1));
    printf("5. %s \n",&b[2]);
    printf("6. %d \n",a[0]);
    printf("7. %s \n",(a+1+1));
    printf("8. %s \n",(a+9/2));
    //printf("%s \n",&a[2]);
    return 0;
}
