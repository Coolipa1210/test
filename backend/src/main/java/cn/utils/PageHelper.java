package cn.utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class PageHelper<T> {	
	private int pageNum=1;//当前页号
	private int pageSize=8;//每页的记录数
	private int total=0;//总记录数
	private int pages=0;//总页数
	private List<T> list=null;//当前页的记录
	private int navigatePages=5;//导航页的个数 
	private int navigateFirstPage=0;//导航条的起始页 
	private int navigateLastPage=0;//导航条最后一页, 
	private int[] navigatepageNums=new int[navigatePages];//导航条中显示的页面的数据数组=[1, 2, 3, 4, 5];	
    private boolean isFirstPage = false;//是否为第一页  
    private boolean isLastPage = false;  //是否为最后一页   
    private boolean hasPreviousPage = false; //是否有前一页   
    private boolean hasNextPage = false; //是否有下一页

	public PageHelper(int pageNum, int pageSize, int total){
    	//201 每一页10条记录 每一屏幕上出现5个导航页号 
    	this.pageNum=pageNum;
    	this.pageSize=pageSize;
    	this.total=total;
    	//total/pageSize  200/10  201/10=10.x 11页
    	this.pages=(this.total%this.pageSize==0)?
    			this.total/this.pageSize:
    			this.total/this.pageSize+1;
    	navigatePages=5; //1 [12345] 2[23456] 3[12345] 4[23456] 5[34567] 尽量让当前页在中间（css美化区分当前页）
    	navigateFirstPage=pageNum;//将当前显示页面放在第一个位置
    	navigateLastPage=pageNum+navigatePages-1;//1+5-1
    	
    	if(pages-pageNum<navigatePages){  //21-17
    		navigatepageNums=new int[]{pages-4,pages-3,pages-2,pages-1,pages};
    	}else{
	    	for(int i=pageNum,j=0;i<pageNum+navigatePages;i++,j++)//1 23456 [12345]   加工当前的页号  总共  17 18 19 20 21页 页号不要超过
	    		navigatepageNums[j]=i;//navigatepageNums[0]=1 ... navigatepageNums[4]=5
    	}
    	isFirstPage=pageNum==1;  //201 21 
    	isLastPage=pageNum==pages;
    	hasPreviousPage=(pageNum>1)&&(pageNum<=pages);
    	hasNextPage=pageNum<pages &&pageNum>=1;
    	//查询第一页 SELECT * FROM tb_product LIMIT (pageNum-1)*pageSize,pageSize
    }    

	public PageHelper() {
		super();
	}
	
	public int getPageNum() {
		return pageNum;
	}
	public void setPageNum(int pageNum) {
		this.pageNum = pageNum;
	}
	public int getPageSize() {
		return pageSize;
	}
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	public int getPages() {
		return pages;
	}
	public void setPages(int pages) {
		this.pages = pages;
	}
	public List<T> getList() {
		return list;
	}
	public void setList(List<T> list) {
		this.list = list;
	}
	public int getNavigatePages() {
		return navigatePages;
	}
	public void setNavigatePages(int navigatePages) {
		this.navigatePages = navigatePages;
	}
	public int getNavigateFirstPage() {
		return navigateFirstPage;
	}
	public void setNavigateFirstPage(int navigateFirstPage) {
		this.navigateFirstPage = navigateFirstPage;
	}
	public int getNavigateLastPage() {
		return navigateLastPage;
	}
	public void setNavigateLastPage(int navigateLastPage) {
		this.navigateLastPage = navigateLastPage;
	}
	public int[] getNavigatepageNums() {
		return navigatepageNums;
	}
	public void setNavigatepageNums(int[] navigatepageNums) {
		this.navigatepageNums = navigatepageNums;
	}
	public boolean isFirstPage() {
		return isFirstPage;
	}
	public void setFirstPage(boolean isFirstPage) {
		this.isFirstPage = isFirstPage;
	}
	public boolean isLastPage() {
		return isLastPage;
	}
	public void setLastPage(boolean isLastPage) {
		this.isLastPage = isLastPage;
	}
	public boolean isHasPreviousPage() {
		return hasPreviousPage;
	}
	public void setHasPreviousPage(boolean hasPreviousPage) {
		this.hasPreviousPage = hasPreviousPage;
	}
	public boolean isHasNextPage() {
		return hasNextPage;
	}
	public void setHasNextPage(boolean hasNextPage) {
		this.hasNextPage = hasNextPage;
	}
	@Override
	public String toString() {
		return "PageHelper [pageNum=" + pageNum + ", pageSize=" + pageSize + ", total=" + total + ", pages=" + pages
				+ ", list=" + list + ", navigatePages=" + navigatePages + ", navigateFirstPage=" + navigateFirstPage
				+ ", navigateLastPage=" + navigateLastPage + ", navigatepageNums=" + Arrays.toString(navigatepageNums)
				+ ", isFirstPage=" + isFirstPage + ", isLastPage=" + isLastPage + ", hasPreviousPage=" + hasPreviousPage
				+ ", hasNextPage=" + hasNextPage + "]";
	}
}