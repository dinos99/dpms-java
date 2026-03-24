package dpms.vo;

import lombok.Data;

@Data
public class UserVo {
	  private Integer userno ;   /* PK_사용자번호  */
	  private String usernm ;    /* 사용자명       */
	  private String userid ;    /* 사용자ID       */
	  private String userpw ;    /* 사용자비밀번호 */
	  private String email ;     /* 이메일         */
	  private String teamid ;    /* 소속팀ID       */
	  private String role ;      /* 직책           */
	  private String stde ;      /* 시작_일자      */
	  private String edde ;      /* 종료_일자      */
	  private String entrnceAt ; /* 투입_코드      */
}
