#include<stdio.h>
int main()
{
	int x;
	printf("enter the value:");
	scanf("%d",&x);
	if(x&1)
	printf("lsb bit set");
	else
	printf("lsb bit not set");
	return 0;
}