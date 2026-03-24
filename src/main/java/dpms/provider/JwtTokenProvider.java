package dpms.provider;
import java.time.ZonedDateTime;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import dpms.vo.UserVo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {
    private final SecretKey key = Keys.hmacShaKeyFor("vVxCODGeulGOdOAmhBSa7Xn9iH1cB0xbZs2AFH5u9OY".getBytes());
    private final long ACCESS_EXPIRE  = 1000 * 60 * 30 ;           // 30분
//    private final long REFRESH_EXPIRE = 1000 * 60 * 60 * 24 * 7; // 7일

//    public String createAccessToken(String userid) { return createToken(userid, ACCESS_EXPIRE); }
//    public String createRefreshToken(String userid) { return createToken(userid, REFRESH_EXPIRE); }

    @SuppressWarnings("unused")
	private String createToken( UserVo member ) {

        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime tokenValidity = now.plusSeconds(ACCESS_EXPIRE);

        Claims claims = Jwts.claims();
        claims.put("userno", member.getUserno());
        claims.put("userid", member.getUserid());
        claims.put("email" , member.getEmail());
        claims.put("role"  , member.getRole());
        
        return Jwts.builder()
			        .setClaims(claims)
			        .setIssuedAt(Date.from(now.toInstant()))
			        .setExpiration(Date.from(tokenValidity.toInstant()))
			        .signWith(key, SignatureAlgorithm.HS256)
			        .compact();
    }
    
    public int getUserno(String token) {
    	Claims claim = parseClaims( token ) ; 
    	return claim.get("userno", Integer.class) ; 
    }
    
    public String getUserid(String token) {
    	Claims claim = parseClaims( token ) ; 
    	return claim.get("userid", String.class) ; 
    }
    
    /**
     * JWT Claims 추출
     * @param accessToken
     * @return JWT Claims
     */
    public Claims parseClaims(String token) {
        try {
            return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
        } catch (ExpiredJwtException e) {
            return e.getClaims();
        }
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (io.jsonwebtoken.security.SecurityException | MalformedJwtException e) {
//        	Log.error("Invalid JWT Token", e);
        	return false ;
        } catch (ExpiredJwtException e) {
//        	Log.error("Expired JWT Token", e);
        	return false ;
        } catch (UnsupportedJwtException e) {
//        	Log.error("Unsupported JWT Token", e);
        	return false ;
        } catch (IllegalArgumentException e) {
//        	Log.error("JWT claims string is empty.", e);
        	return false ;
        }
    }
}