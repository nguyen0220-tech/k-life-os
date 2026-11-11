package kr.ac.catholic.klifeos.core.feature.timetable.port.out;


public interface TimetableLockPort {

    boolean tryLock(Long userId);

    void unlock(Long userId);
}
