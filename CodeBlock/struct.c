#include <conio.h>
#include <stdio.h>
#include <string.h>

struct Books {
    int id;
    char name;
    double price;
}s1;

int main()
{ /*
int *p = 10;
printf("%d ",p);
int a= p+1;
int b= *(p+1);

printf("%d %d ", a,b);

}

*/

int a =sizeof(s1);
printf("%d",a);
}

