package com.entity.model;

import com.entity.NingbosightEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 宁波景点
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-04-08 14:27:24
 */
public class NingbosightModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 图片
	 */
	
	private String imgurl;
		
	/**
	 * 热度
	 */
	
	private Double hotscore;
		
	/**
	 * 评分
	 */
	
	private Double score;
		
	/**
	 * 地点
	 */
	
	private String address;
		
	/**
	 * 点评数
	 */
	
	private Integer recommentnum;
		
	/**
	 * 点评用户
	 */
	
	private String commentuser;
		
	/**
	 * 评论内容
	 */
	
	private String commenttext;
		
	/**
	 * 详情地址
	 */
	
	private String detailurl;
		
	/**
	 * 赞
	 */
	
	private Integer thumbsupnum;
		
	/**
	 * 踩
	 */
	
	private Integer crazilynum;
		
	/**
	 * 最近点击时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date clicktime;
		
	/**
	 * 点击次数
	 */
	
	private Integer clicknum;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setImgurl(String imgurl) {
		this.imgurl = imgurl;
	}
	
	/**
	 * 获取：图片
	 */
	public String getImgurl() {
		return imgurl;
	}
				
	
	/**
	 * 设置：热度
	 */
	 
	public void setHotscore(Double hotscore) {
		this.hotscore = hotscore;
	}
	
	/**
	 * 获取：热度
	 */
	public Double getHotscore() {
		return hotscore;
	}
				
	
	/**
	 * 设置：评分
	 */
	 
	public void setScore(Double score) {
		this.score = score;
	}
	
	/**
	 * 获取：评分
	 */
	public Double getScore() {
		return score;
	}
				
	
	/**
	 * 设置：地点
	 */
	 
	public void setAddress(String address) {
		this.address = address;
	}
	
	/**
	 * 获取：地点
	 */
	public String getAddress() {
		return address;
	}
				
	
	/**
	 * 设置：点评数
	 */
	 
	public void setRecommentnum(Integer recommentnum) {
		this.recommentnum = recommentnum;
	}
	
	/**
	 * 获取：点评数
	 */
	public Integer getRecommentnum() {
		return recommentnum;
	}
				
	
	/**
	 * 设置：点评用户
	 */
	 
	public void setCommentuser(String commentuser) {
		this.commentuser = commentuser;
	}
	
	/**
	 * 获取：点评用户
	 */
	public String getCommentuser() {
		return commentuser;
	}
				
	
	/**
	 * 设置：评论内容
	 */
	 
	public void setCommenttext(String commenttext) {
		this.commenttext = commenttext;
	}
	
	/**
	 * 获取：评论内容
	 */
	public String getCommenttext() {
		return commenttext;
	}
				
	
	/**
	 * 设置：详情地址
	 */
	 
	public void setDetailurl(String detailurl) {
		this.detailurl = detailurl;
	}
	
	/**
	 * 获取：详情地址
	 */
	public String getDetailurl() {
		return detailurl;
	}
				
	
	/**
	 * 设置：赞
	 */
	 
	public void setThumbsupnum(Integer thumbsupnum) {
		this.thumbsupnum = thumbsupnum;
	}
	
	/**
	 * 获取：赞
	 */
	public Integer getThumbsupnum() {
		return thumbsupnum;
	}
				
	
	/**
	 * 设置：踩
	 */
	 
	public void setCrazilynum(Integer crazilynum) {
		this.crazilynum = crazilynum;
	}
	
	/**
	 * 获取：踩
	 */
	public Integer getCrazilynum() {
		return crazilynum;
	}
				
	
	/**
	 * 设置：最近点击时间
	 */
	 
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
				
	
	/**
	 * 设置：点击次数
	 */
	 
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
