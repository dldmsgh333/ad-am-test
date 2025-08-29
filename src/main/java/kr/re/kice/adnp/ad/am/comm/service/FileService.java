//
//package kr.re.kice.adnp.ad.am.comm.service;
//
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.util.Base64;
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.multipart.MultipartFile;
//
//import kr.re.kice.adnp.ad.am.comm.CHashMap;
//import kr.re.kice.adnp.ad.am.dao.FileDao;
//import kr.re.kice.adnp.ad.am.model.vo.AsbAtchFileCnVO;
//import kr.re.kice.adnp.ad.am.model.vo.AsbAtchFileDVO;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//
///**
// * ==================================================================================================
// * @FileName : FileService.java
// * @Description : 첨부파일 처리 비즈니스 로직을 담당하는 서비스 클래스.
// *              application.yml의 file.storage.strategy 설정에 따라 분기하여 동작합니다.
// * ==================================================================================================
// */
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class FileService {
//
//    private final FileDao fileDao;
//
//    // application.yml에 정의된 파일 저장 전략 주입
//    @Value("${file.storage.strategy:db}")
//    private String storageStrategy;
//
//    // application.yml에 정의된 파일 업로드 경로 주입
//    @Value("${file.upload.path:/data/uploads/}")
//    private String uploadPath;
//
//    /**
//     * 주어진 데이터 일련번호(dataSn)에 연결된 첨부파일 목록을 조회합니다.
//     * storageStrategy에 따라 파일 콘텐츠(Base64) 또는 파일 경로를 함께 반환합니다.
//     *
//     * @param dataSn 원본 데이터 일련번호
//     * @return 첨부파일 정보 리스트 (CHashMap 형태)
//     */
//    @Transactional(readOnly = true)
//    public List<CHashMap> getFilesByDataSn(Long dataSn) {
//        List<AsbAtchFileDVO> fileDVOs = fileDao.selectAtchFileDList(dataSn);
//        List<CHashMap> resultList = new java.util.ArrayList<>();
//
//        for (AsbAtchFileDVO dvo : fileDVOs) {
//            CHashMap fileMap = new CHashMap();
//            fileMap.putAll((Map<? extends String, ? extends Object>) dvo);
//
//            // 저장 전략이 'db'인 경우, Base64로 인코딩된 파일 내용을 추가로 조회하여 반환
//            if ("db".equalsIgnoreCase(dvo.getStorageTypeCd())) {
//                AsbAtchFileCnVO cnVO = fileDao.selectAtchFileCn(dvo.getAtchFileSn());
//                if (cnVO != null) {
//                    fileMap.put("fileCn", cnVO.getFileCn());
//                }
//            }
//            resultList.add(fileMap);
//        }
//        return resultList;
//    }
//
//    /**
//     * 첨부파일을 저장합니다.
//     * 기존에 연결된 파일이 있다면 모두 삭제하고 새로운 파일 목록으로 대체합니다.
//     *
//     * @param dataSn      원본 데이터 일련번호
//     * @param atchFiles   저장할 파일 목록 (MultipartFile 리스트)
//     * @param userInfo    사용자 정보 (frstRgtrId, lastMdfrId 설정에 사용)
//     * @throws IOException 파일 처리 중 예외 발생 시
//     */
//    @Transactional
//    public void saveFiles(Long dataSn, List<MultipartFile> atchFiles, CHashMap userInfo) throws IOException {
//        // 1. 기존 파일 정보 삭제 (논리적/물리적)
//        deleteFilesByDataSn(dataSn);
//
//        if (atchFiles == null || atchFiles.isEmpty()) {
//            return; // 새로 저장할 파일이 없으면 여기서 종료
//        }
//
//        // 2. 새로운 파일 저장
//        for (MultipartFile file : atchFiles) {
//            if (file.isEmpty()) continue;
//
//            // 고유한 파일 일련번호 생성 (시퀀스 또는 다른 방법으로 대체 가능)
//            long atchFileSn = System.currentTimeMillis(); // 예시: 현재 시간으로 생성
//
//            AsbAtchFileDVO dvo = new AsbAtchFileDVO();
//            dvo.setAtchFileSn(atchFileSn);
//            dvo.setDataSn(dataSn);
//            dvo.setStorageTypeCd(storageStrategy.toUpperCase());
//            dvo.setFileNm(file.getOriginalFilename());
//            dvo.setFileSize(file.getSize());
//            dvo.setMimeType(file.getContentType());
//            dvo.setFrstRgtrId((String) userInfo.get("userId"));
//            dvo.setLastMdfrId((String) userInfo.get("userId"));
//
//            if ("server".equalsIgnoreCase(storageStrategy)) {
//                // [서버 저장 방식]
//                // 1. 유니크한 파일명 생성 (덮어쓰기 방지)
//                String uniqueFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
//                Path targetPath = Paths.get(uploadPath, uniqueFileName);
//
//                // 2. 디렉터리가 없으면 생성
//                Files.createDirectories(targetPath.getParent());
//
//                // 3. 파일 저장
//                file.transferTo(targetPath.toFile());
//                log.info("File stored at: {}", targetPath.toString());
//
//                dvo.setFilePath(targetPath.toString());
//                fileDao.insertAtchFileD(dvo);
//
//            } else {
//                // [DB 저장 방식]
//                // 1. 파일 내용을 Base64로 인코딩
//                String base64Content = Base64.getEncoder().encodeToString(file.getBytes());
//
//                // 2. 메타데이터와 콘텐츠를 각각의 테이블에 저장
//                fileDao.insertAtchFileD(dvo);
//                AsbAtchFileCnVO cnVO = new AsbAtchFileCnVO();
//                cnVO.setAtchFileSn(atchFileSn);
//                cnVO.setFileCn(base64Content);
//                fileDao.insertAtchFileCn(cnVO);
//                log.info("File stored in DB with atchFileSn: {}", atchFileSn);
//            }
//        }
//    }
//
//    /**
//     * 주어진 데이터 일련번호(dataSn)에 연결된 모든 첨부파일을 삭제합니다.
//     * - 메타데이터는 논리적 삭제 (del_yn = 'Y')
//     * - 콘텐츠(DB 저장 시)는 물리적 삭제
//     *
//     * @param dataSn 원본 데이터 일련번호
//     */
//    @Transactional
//    public void deleteFilesByDataSn(Long dataSn) {
//        // 연결된 파일 콘텐츠(cn) 물리적 삭제
//        fileDao.deleteAtchFileCnPhysically(dataSn);
//        // 연결된 파일 메타데이터(d) 논리적 삭제
//        fileDao.deleteAtchFileLogically(dataSn);
//        log.info("Deleted files associated with dataSn: {}", dataSn);
//    }
//}
