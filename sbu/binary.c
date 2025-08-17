#include<stdio.h>
int main(){
    int arr[]={1,3,5,7,9,10,12,15};
    int n=sizeof(arr)/sizeof(arr[0]);
    int lo=0;
    int hi=n-1;
    int target;
    int idx=-1;
    printf("enter target element");
    scanf("%d",&target);
    while(lo<=hi){
        int mid= lo+ (hi-lo)/2;
        if(arr[mid]==target){
            printf("element is found\n");
            idx=mid;
            break;
        }
        else if(arr[mid]<target) lo=mid+1;
        else hi=mid-1;
    }
    printf("%d",idx);
    return 0;
}